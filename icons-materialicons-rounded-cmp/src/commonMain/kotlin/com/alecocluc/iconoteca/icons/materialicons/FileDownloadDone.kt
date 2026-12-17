package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FileDownloadDone: ImageVector
    get() {
        if (_FileDownloadDone != null) {
            return _FileDownloadDone!!
        }
        _FileDownloadDone = ImageVector.Builder(
            name = "FileDownloadDone",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.42f, 4.71f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(9.53f, 13.2f)
                lineTo(5.99f, 9.66f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(4.24f, 4.24f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(9.19f, -9.19f)
                curveToRelative(0.4f, -0.39f, 0.4f, -1.02f, 0f, -1.41f)
                close()
                moveTo(6f, 20f)
                horizontalLineToRelative(12f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                close()
            }
        }.build()
        return _FileDownloadDone!!
    }

@Suppress("ObjectPropertyName")
private var _FileDownloadDone: ImageVector? = null
