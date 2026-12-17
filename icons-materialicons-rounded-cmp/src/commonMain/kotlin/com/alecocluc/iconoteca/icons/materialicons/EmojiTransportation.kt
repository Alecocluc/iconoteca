package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.EmojiTransportation: ImageVector
    get() {
        if (_EmojiTransportation != null) {
            return _EmojiTransportation!!
        }
        _EmojiTransportation = ImageVector.Builder(
            name = "EmojiTransportation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.99f, 14.77f)
                lineToRelative(-1.43f, -4.11f)
                curveToRelative(-0.14f, -0.4f, -0.52f, -0.66f, -0.97f, -0.66f)
                horizontalLineTo(12.4f)
                curveToRelative(-0.46f, 0f, -0.83f, 0.26f, -0.98f, 0.66f)
                lineTo(10f, 14.77f)
                verticalLineToRelative(5.24f)
                curveToRelative(0f, 0.55f, 0.45f, 0.99f, 1f, 0.99f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0.01f)
                lineToRelative(-0.01f, -5.24f)
                close()
                moveToRelative(-10.38f, -1.43f)
                lineToRelative(0.69f, -2f)
                curveToRelative(0.05f, -0.2f, 0.24f, -0.34f, 0.46f, -0.34f)
                horizontalLineToRelative(6.48f)
                curveToRelative(0.21f, 0f, 0.4f, 0.14f, 0.47f, 0.34f)
                lineToRelative(0.69f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, 0.66f)
                horizontalLineToRelative(-7.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, -0.66f)
                close()
                moveToRelative(0.38f, 3.66f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(8f, 0f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 4.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(1f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(8f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4f)
                horizontalLineTo(3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(1f)
                verticalLineTo(9.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 11f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                close()
                moveToRelative(5f, -6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(5f, 15f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _EmojiTransportation!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiTransportation: ImageVector? = null
