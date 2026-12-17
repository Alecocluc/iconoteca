package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BrowseGallery: ImageVector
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
            ) {
                moveTo(9f, 3f)
                arcToRelative(9f, 9f, 0f, true, false, 0.001f, 18.001f)
                arcTo(9f, 9f, 0f, false, false, 9f, 3f)
                close()
                moveToRelative(2.09f, 12.5f)
                lineTo(8.59f, 13f)
                curveToRelative(-0.38f, -0.38f, -0.59f, -0.88f, -0.59f, -1.41f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(3.59f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, 1.41f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.99f, 5.08f)
                curveToRelative(0f, 0.37f, 0.21f, 0.69f, 0.53f, 0.88f)
                arcToRelative(6.98f, 6.98f, 0f, false, true, 0f, 12.08f)
                curveToRelative(-0.32f, 0.19f, -0.53f, 0.51f, -0.53f, 0.88f)
                curveToRelative(0f, 0.77f, 0.84f, 1.25f, 1.51f, 0.86f)
                curveTo(22.18f, 18.22f, 24f, 15.32f, 24f, 12f)
                curveToRelative(0f, -3.32f, -1.82f, -6.22f, -4.5f, -7.78f)
                curveToRelative(-0.67f, -0.39f, -1.51f, 0.09f, -1.51f, 0.86f)
                close()
            }
        }.build()
        return _BrowseGallery!!
    }

@Suppress("ObjectPropertyName")
private var _BrowseGallery: ImageVector? = null
