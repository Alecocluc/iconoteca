package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.LocalPharmacy: ImageVector
    get() {
        if (_LocalPharmacy != null) {
            return _LocalPharmacy!!
        }
        _LocalPharmacy = ImageVector.Builder(
            name = "LocalPharmacy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5.11f, 19f)
                horizontalLineToRelative(13.78f)
                lineToRelative(-1.79f, -5.37f)
                lineToRelative(-0.21f, -0.63f)
                lineToRelative(0.21f, -0.63f)
                lineTo(18.89f, 7f)
                horizontalLineTo(5.11f)
                lineToRelative(1.79f, 5.37f)
                lineToRelative(0.21f, 0.63f)
                lineToRelative(-0.21f, 0.63f)
                lineTo(5.11f, 19f)
                close()
                moveTo(8f, 12f)
                horizontalLineToRelative(3f)
                verticalLineTo(9f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-3f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 21f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-2f)
                lineToRelative(-2f, -6f)
                lineToRelative(2f, -6f)
                verticalLineTo(5f)
                horizontalLineToRelative(-2.64f)
                lineToRelative(1.14f, -3.14f)
                lineTo(17.15f, 1f)
                lineToRelative(-1.46f, 4f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                lineToRelative(2f, 6f)
                lineToRelative(-2f, 6f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(3.9f, -8.63f)
                lineTo(5.11f, 7f)
                horizontalLineToRelative(13.78f)
                lineToRelative(-1.79f, 5.37f)
                lineToRelative(-0.21f, 0.63f)
                lineToRelative(0.21f, 0.63f)
                lineTo(18.89f, 19f)
                horizontalLineTo(5.11f)
                lineToRelative(1.79f, -5.37f)
                lineToRelative(0.21f, -0.63f)
                lineToRelative(-0.21f, -0.63f)
                close()
                moveTo(11f, 17f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-3f)
                verticalLineTo(9f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                horizontalLineTo(8f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _LocalPharmacy!!
    }

@Suppress("ObjectPropertyName")
private var _LocalPharmacy: ImageVector? = null
