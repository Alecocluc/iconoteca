package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.CloudUpload: ImageVector
    get() {
        if (_CloudUpload != null) {
            return _CloudUpload!!
        }
        _CloudUpload = ImageVector.Builder(
            name = "CloudUpload",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 7f)
                curveTo(9.015f, 7f, 7f, 9.015f, 7f, 11.5f)
                curveTo(7f, 13.985f, 9.015f, 16f, 11.5f, 16f)
                curveTo(13.985f, 16f, 16f, 13.985f, 16f, 11.5f)
                curveTo(16f, 9.015f, 13.985f, 7f, 11.5f, 7f)
                close()
                moveTo(13.854f, 11.854f)
                curveTo(13.659f, 12.049f, 13.342f, 12.049f, 13.147f, 11.854f)
                lineTo(12.001f, 10.708f)
                verticalLineTo(14.001f)
                curveTo(12.001f, 14.277f, 11.777f, 14.501f, 11.501f, 14.501f)
                curveTo(11.225f, 14.501f, 11.001f, 14.277f, 11.001f, 14.001f)
                verticalLineTo(10.708f)
                lineTo(9.855f, 11.854f)
                curveTo(9.66f, 12.049f, 9.343f, 12.049f, 9.148f, 11.854f)
                curveTo(8.953f, 11.659f, 8.953f, 11.342f, 9.148f, 11.147f)
                lineTo(11.148f, 9.147f)
                curveTo(11.196f, 9.099f, 11.251f, 9.063f, 11.31f, 9.039f)
                curveTo(11.368f, 9.015f, 11.432f, 9.001f, 11.498f, 9.001f)
                horizontalLineTo(11.504f)
                curveTo(11.571f, 9.001f, 11.634f, 9.015f, 11.692f, 9.039f)
                curveTo(11.75f, 9.063f, 11.805f, 9.099f, 11.852f, 9.145f)
                lineTo(11.855f, 9.148f)
                lineTo(13.855f, 11.148f)
                curveTo(14.05f, 11.343f, 14.05f, 11.66f, 13.855f, 11.855f)
                lineTo(13.854f, 11.854f)
                close()
                moveTo(4.25f, 12f)
                horizontalLineTo(6f)
                verticalLineTo(13f)
                horizontalLineTo(4.25f)
                curveTo(2.455f, 13f, 1f, 11.545f, 1f, 9.75f)
                curveTo(1f, 8.029f, 2.338f, 6.62f, 4.03f, 6.507f)
                curveTo(4.273f, 4.53f, 5.958f, 3f, 8f, 3f)
                curveTo(9.862f, 3f, 11.411f, 4.278f, 11.857f, 6f)
                horizontalLineTo(10.811f)
                curveTo(10.397f, 4.838f, 9.303f, 4f, 8f, 4f)
                curveTo(6.343f, 4f, 5f, 5.343f, 5f, 7f)
                curveTo(5f, 7.276f, 4.776f, 7.5f, 4.5f, 7.5f)
                horizontalLineTo(4.25f)
                curveTo(3.007f, 7.5f, 2f, 8.507f, 2f, 9.75f)
                curveTo(2f, 10.993f, 3.007f, 12f, 4.25f, 12f)
                close()
            }
        }.build()
        return _CloudUpload!!
    }

@Suppress("ObjectPropertyName")
private var _CloudUpload: ImageVector? = null
