package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.EmojiTransportation: ImageVector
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
                moveTo(20.57f, 10.66f)
                curveToRelative(-0.14f, -0.4f, -0.52f, -0.66f, -0.97f, -0.66f)
                horizontalLineToRelative(-7.19f)
                curveToRelative(-0.46f, 0f, -0.83f, 0.26f, -0.98f, 0.66f)
                lineTo(10f, 14.77f)
                lineToRelative(0.01f, 5.51f)
                curveToRelative(0f, 0.38f, 0.31f, 0.72f, 0.69f, 0.72f)
                horizontalLineToRelative(0.62f)
                curveToRelative(0.38f, 0f, 0.68f, -0.38f, 0.68f, -0.76f)
                verticalLineTo(19f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1.24f)
                curveToRelative(0f, 0.38f, 0.31f, 0.76f, 0.69f, 0.76f)
                horizontalLineToRelative(0.61f)
                curveToRelative(0.38f, 0f, 0.69f, -0.34f, 0.69f, -0.72f)
                lineToRelative(0.01f, -1.37f)
                verticalLineToRelative(-4.14f)
                lineToRelative(-1.43f, -4.11f)
                close()
                moveToRelative(-8.16f, 0.34f)
                horizontalLineToRelative(7.19f)
                lineToRelative(1.03f, 3f)
                horizontalLineToRelative(-9.25f)
                lineToRelative(1.03f, -3f)
                close()
                moveTo(12f, 17f)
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
                moveTo(14f, 9f)
                horizontalLineToRelative(1f)
                verticalLineTo(3f)
                horizontalLineTo(7f)
                verticalLineToRelative(5f)
                horizontalLineTo(2f)
                verticalLineToRelative(13f)
                horizontalLineToRelative(1f)
                verticalLineTo(9f)
                horizontalLineToRelative(5f)
                verticalLineTo(4f)
                horizontalLineToRelative(6f)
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
