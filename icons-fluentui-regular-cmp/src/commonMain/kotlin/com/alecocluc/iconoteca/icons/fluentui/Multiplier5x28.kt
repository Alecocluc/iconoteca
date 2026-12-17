package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Multiplier5x28: ImageVector
    get() {
        if (_Multiplier5x28 != null) {
            return _Multiplier5x28!!
        }
        _Multiplier5x28 = ImageVector.Builder(
            name = "Multiplier5x28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 8f)
                curveToRelative(-0.4f, 0f, -0.73f, 0.31f, -0.75f, 0.7f)
                lineToRelative(-0.25f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.84f, 0.8f)
                lineToRelative(2.57f, -0.31f)
                arcToRelative(2.54f, 2.54f, 0f, true, true, 0.3f, 5.06f)
                horizontalLineToRelative(-0.3f)
                curveToRelative(-0.84f, 0f, -1.63f, -0.36f, -2.17f, -1f)
                lineToRelative(-0.42f, -0.49f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.14f, 0.98f)
                lineToRelative(0.42f, 0.5f)
                arcToRelative(4.35f, 4.35f, 0f, false, false, 3.3f, 1.51f)
                horizontalLineToRelative(0.3f)
                arcToRelative(4.04f, 4.04f, 0f, true, false, -0.47f, -8.05f)
                lineToRelative(-1.68f, 0.2f)
                lineToRelative(0.16f, -2.9f)
                horizontalLineToRelative(4.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(9.5f)
                close()
                moveToRelative(7.72f, 6.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineTo(20f, 15.94f)
                lineToRelative(1.72f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineTo(21.06f, 17f)
                lineToRelative(1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(20f, 18.06f)
                lineToRelative(-1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineTo(18.94f, 17f)
                lineToRelative(-1.72f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(6.5f, 19.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
        }.build()
        return _Multiplier5x28!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier5x28: ImageVector? = null
