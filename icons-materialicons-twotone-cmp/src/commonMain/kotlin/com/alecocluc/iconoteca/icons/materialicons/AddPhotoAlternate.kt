package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AddPhotoAlternate: ImageVector
    get() {
        if (_AddPhotoAlternate != null) {
            return _AddPhotoAlternate!!
        }
        _AddPhotoAlternate = ImageVector.Builder(
            name = "AddPhotoAlternate",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.21f, 16.83f)
                lineToRelative(-1.96f, -2.36f)
                lineTo(5.5f, 18f)
                horizontalLineToRelative(11f)
                lineToRelative(-3.54f, -4.71f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(16.5f, 18f)
                horizontalLineToRelative(-11f)
                lineToRelative(2.75f, -3.53f)
                lineToRelative(1.96f, 2.36f)
                lineToRelative(2.75f, -3.54f)
                lineTo(16.5f, 18f)
                close()
                moveTo(17f, 7f)
                horizontalLineToRelative(-3f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(14f)
                verticalLineTo(10f)
                horizontalLineToRelative(-1f)
                verticalLineTo(7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4f)
                verticalLineTo(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.99f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                close()
                moveToRelative(-2f, 16f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineTo(4f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(10f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(10f)
                close()
            }
        }.build()
        return _AddPhotoAlternate!!
    }

@Suppress("ObjectPropertyName")
private var _AddPhotoAlternate: ImageVector? = null
