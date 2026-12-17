package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FileDownloadOff: ImageVector
    get() {
        if (_FileDownloadOff != null) {
            return _FileDownloadOff!!
        }
        _FileDownloadOff = ImageVector.Builder(
            name = "FileDownloadOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 6.17f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(1.59f)
                curveToRelative(0.89f, 0f, 1.33f, 1.08f, 0.7f, 1.71f)
                lineToRelative(-1.88f, 1.88f)
                lineTo(9f, 6.17f)
                close()
                moveToRelative(11.49f, 14.32f)
                lineTo(3.51f, 3.51f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.1f, 4.92f)
                lineToRelative(4.5f, 4.5f)
                curveToRelative(-0.26f, 0.37f, -0.28f, 0.91f, 0.1f, 1.28f)
                lineToRelative(4.59f, 4.59f)
                curveToRelative(0.35f, 0.35f, 0.88f, 0.37f, 1.27f, 0.09f)
                lineTo(15.17f, 18f)
                horizontalLineTo(6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(11.17f)
                lineToRelative(1.9f, 1.9f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                curveToRelative(0.4f, -0.39f, 0.4f, -1.02f, 0.01f, -1.41f)
                close()
            }
        }.build()
        return _FileDownloadOff!!
    }

@Suppress("ObjectPropertyName")
private var _FileDownloadOff: ImageVector? = null
