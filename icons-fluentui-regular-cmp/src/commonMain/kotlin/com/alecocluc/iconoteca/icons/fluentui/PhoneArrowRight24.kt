package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneArrowRight24: ImageVector
    get() {
        if (_PhoneArrowRight24 != null) {
            return _PhoneArrowRight24!!
        }
        _PhoneArrowRight24 = ImageVector.Builder(
            name = "PhoneArrowRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 2f)
                curveTo(14.99f, 2f, 16f, 3f, 16f, 4.25f)
                verticalLineToRelative(5.77f)
                curveToRelative(-0.52f, 0.04f, -1.02f, 0.14f, -1.5f, 0.3f)
                verticalLineTo(4.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(5.13f)
                curveToRelative(0.46f, 0.6f, 1.02f, 1.1f, 1.66f, 1.5f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(4.25f)
                curveTo(4f, 3.01f, 5f, 2f, 6.25f, 2f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(2.75f, 9f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(0.22f, 2.59f)
                lineToRelative(-0.07f, 0.06f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.56f)
                lineToRelative(0.06f, 0.07f)
                lineTo(18.29f, 16f)
                horizontalLineTo(13.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.41f)
                verticalLineToRelative(0.18f)
                curveToRelative(0.04f, 0.2f, 0.2f, 0.36f, 0.4f, 0.4f)
                lineToRelative(0.1f, 0.01f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-1.65f, 1.65f)
                lineToRelative(-0.06f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(0.06f, -0.07f)
                lineToRelative(2.53f, -2.53f)
                lineToRelative(0.04f, -0.05f)
                lineToRelative(0.04f, -0.08f)
                lineToRelative(0.03f, -0.08f)
                verticalLineTo(16.39f)
                lineToRelative(-0.03f, -0.08f)
                lineToRelative(-0.04f, -0.08f)
                lineToRelative(-0.04f, -0.05f)
                lineToRelative(-2.53f, -2.53f)
                lineToRelative(-0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.49f, -0.04f)
                lineToRelative(-0.07f, 0.04f)
                close()
                moveToRelative(-6.64f, 3.91f)
                curveToRelative(0.08f, 0.52f, 0.22f, 1.03f, 0.42f, 1.5f)
                horizontalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.33f)
                close()
            }
        }.build()
        return _PhoneArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneArrowRight24: ImageVector? = null
