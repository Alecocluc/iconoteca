package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BrightnessLow28: ImageVector
    get() {
        if (_BrightnessLow28 != null) {
            return _BrightnessLow28!!
        }
        _BrightnessLow28 = ImageVector.Builder(
            name = "BrightnessLow28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.75f, 4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.5f)
                close()
                moveTo(20f, 14f)
                arcToRelative(6f, 6f, 0f, true, true, -12f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-1.5f, 0f)
                arcTo(4.5f, 4.5f, 0f, false, false, 14f, 9.5f)
                verticalLineToRelative(9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                close()
                moveToRelative(5.5f, 0f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                close()
                moveToRelative(-9.25f, 7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.5f)
                close()
                moveTo(7f, 14f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                close()
                moveToRelative(0.78f, -7.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(1f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineToRelative(-1f, -1f)
                close()
                moveTo(6.72f, 21.28f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(1f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-1f, 1f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                close()
                moveToRelative(13.5f, -14.56f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(1f, -1f)
                close()
                moveToRelative(1.06f, 14.56f)
                curveToRelative(-0.3f, 0.3f, -0.77f, 0.3f, -1.06f, 0f)
                lineToRelative(-0.99f, -0.99f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(0.99f, 0.99f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                close()
            }
        }.build()
        return _BrightnessLow28!!
    }

@Suppress("ObjectPropertyName")
private var _BrightnessLow28: ImageVector? = null
