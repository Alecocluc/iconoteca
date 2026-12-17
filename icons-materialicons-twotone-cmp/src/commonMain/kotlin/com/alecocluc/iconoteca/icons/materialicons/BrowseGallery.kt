package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.BrowseGallery: ImageVector
    get() {
        if (_BrowseGallery != null) {
            return _BrowseGallery!!
        }
        _BrowseGallery = ImageVector.Builder(
            name = "BrowseGallery",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9f, 5f)
                curveToRelative(-3.86f, 0f, -7f, 3.14f, -7f, 7f)
                reflectiveCurveToRelative(3.14f, 7f, 7f, 7f)
                reflectiveCurveToRelative(7f, -3.14f, 7f, -7f)
                reflectiveCurveToRelative(-3.14f, -7f, -7f, -7f)
                close()
                moveToRelative(2.79f, 11.21f)
                lineTo(8f, 12.41f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4.59f)
                lineToRelative(3.21f, 3.21f)
                lineToRelative(-1.42f, 1.41f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 3f)
                arcToRelative(9f, 9f, 0f, true, false, 0.001f, 18.001f)
                arcTo(9f, 9f, 0f, false, false, 9f, 3f)
                close()
                moveToRelative(0f, 16f)
                curveToRelative(-3.86f, 0f, -7f, -3.14f, -7f, -7f)
                reflectiveCurveToRelative(3.14f, -7f, 7f, -7f)
                reflectiveCurveToRelative(7f, 3.14f, 7f, 7f)
                reflectiveCurveToRelative(-3.14f, 7f, -7f, 7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 7f)
                horizontalLineTo(8f)
                verticalLineToRelative(5.41f)
                lineToRelative(3.79f, 3.8f)
                lineToRelative(1.42f, -1.42f)
                lineToRelative(-3.21f, -3.2f)
                close()
                moveToRelative(7.99f, -3.48f)
                verticalLineToRelative(2.16f)
                arcTo(6.99f, 6.99f, 0f, false, true, 22f, 12f)
                curveToRelative(0f, 2.79f, -1.64f, 5.2f, -4.01f, 6.32f)
                verticalLineToRelative(2.16f)
                curveTo(21.48f, 19.24f, 24f, 15.91f, 24f, 12f)
                reflectiveCurveToRelative(-2.52f, -7.24f, -6.01f, -8.48f)
                close()
            }
        }.build()
        return _BrowseGallery!!
    }

@Suppress("ObjectPropertyName")
private var _BrowseGallery: ImageVector? = null
