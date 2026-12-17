package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardArrowRight24: ImageVector
    get() {
        if (_ClipboardArrowRight24 != null) {
            return _ClipboardArrowRight24!!
        }
        _ClipboardArrowRight24 = ImageVector.Builder(
            name = "ClipboardArrowRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 2f)
                curveToRelative(1.16f, 0f, 2.11f, 0.88f, 2.24f, 2f)
                horizontalLineToRelative(1.76f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineToRelative(5.25f)
                curveToRelative(-0.47f, -0.2f, -0.98f, -0.34f, -1.5f, -0.42f)
                verticalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-2.13f)
                curveToRelative(-0.4f, 0.6f, -1.09f, 1f, -1.87f, 1f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-0.78f, 0f, -1.47f, -0.4f, -1.87f, -1f)
                horizontalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(5.48f)
                curveToRelative(0.29f, 0.55f, 0.65f, 1.06f, 1.08f, 1.5f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(6.25f)
                curveTo(4f, 5.01f, 5f, 4f, 6.25f, 4f)
                horizontalLineToRelative(1.76f)
                curveToRelative(0.13f, -1.13f, 1.08f, -2f, 2.24f, -2f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(2.24f, 2.1f)
                lineToRelative(0.01f, 0.15f)
                verticalLineTo(4.1f)
                close()
                moveToRelative(-2.24f, -0.6f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(9.25f, 14f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-8.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(19.29f, 17f)
                horizontalLineTo(14.5f)
                close()
            }
        }.build()
        return _ClipboardArrowRight24!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardArrowRight24: ImageVector? = null
