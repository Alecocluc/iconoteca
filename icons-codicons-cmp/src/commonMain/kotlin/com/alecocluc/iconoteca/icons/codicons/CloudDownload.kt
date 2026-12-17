package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.CloudDownload: ImageVector
    get() {
        if (_CloudDownload != null) {
            return _CloudDownload!!
        }
        _CloudDownload = ImageVector.Builder(
            name = "CloudDownload",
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
                lineTo(11.854f, 13.854f)
                curveTo(11.806f, 13.902f, 11.751f, 13.938f, 11.692f, 13.963f)
                curveTo(11.634f, 13.987f, 11.57f, 14f, 11.504f, 14.001f)
                horizontalLineTo(11.498f)
                curveTo(11.431f, 14.001f, 11.368f, 13.987f, 11.31f, 13.963f)
                curveTo(11.252f, 13.939f, 11.197f, 13.903f, 11.15f, 13.857f)
                lineTo(11.147f, 13.854f)
                lineTo(9.147f, 11.854f)
                curveTo(8.952f, 11.659f, 8.952f, 11.342f, 9.147f, 11.147f)
                curveTo(9.342f, 10.952f, 9.659f, 10.952f, 9.854f, 11.147f)
                lineTo(11f, 12.294f)
                verticalLineTo(9.001f)
                curveTo(11f, 8.725f, 11.224f, 8.501f, 11.5f, 8.501f)
                curveTo(11.776f, 8.501f, 12f, 8.725f, 12f, 9.001f)
                verticalLineTo(12.294f)
                lineTo(13.146f, 11.147f)
                curveTo(13.341f, 10.952f, 13.658f, 10.952f, 13.853f, 11.147f)
                curveTo(14.048f, 11.342f, 14.048f, 11.659f, 13.853f, 11.854f)
                horizontalLineTo(13.854f)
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
        return _CloudDownload!!
    }

@Suppress("ObjectPropertyName")
private var _CloudDownload: ImageVector? = null
