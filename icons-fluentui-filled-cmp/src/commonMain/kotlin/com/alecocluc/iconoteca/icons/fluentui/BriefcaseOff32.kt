package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BriefcaseOff32: ImageVector
    get() {
        if (_BriefcaseOff32 != null) {
            return _BriefcaseOff32!!
        }
        _BriefcaseOff32 = ImageVector.Builder(
            name = "BriefcaseOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.07f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineToRelative(26f, 26f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineToRelative(-1.78f, -1.77f)
                curveToRelative(-0.25f, 0.04f, -0.52f, 0.07f, -0.79f, 0.07f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 23.5f)
                verticalLineToRelative(-6.31f)
                arcTo(6.48f, 6.48f, 0f, false, false, 6.5f, 19f)
                horizontalLineTo(13f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.5f, 0f, 0.96f, -0.25f, 1.23f, -0.64f)
                lineToRelative(-5.1f, -5.09f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13f, 16.5f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.23f, -9f)
                horizontalLineToRelative(0.1f)
                lineToRelative(-4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                close()
                moveTo(30f, 23.5f)
                curveToRelative(0f, 0.9f, -0.27f, 1.75f, -0.73f, 2.45f)
                lineTo(22.32f, 19f)
                horizontalLineToRelative(3.18f)
                curveToRelative(1.75f, 0f, 3.33f, -0.7f, 4.5f, -1.81f)
                verticalLineToRelative(6.31f)
                close()
                moveTo(19f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                horizontalLineToRelative(-5.18f)
                lineTo(10f, 6.68f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(-6f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _BriefcaseOff32!!
    }

@Suppress("ObjectPropertyName")
private var _BriefcaseOff32: ImageVector? = null
