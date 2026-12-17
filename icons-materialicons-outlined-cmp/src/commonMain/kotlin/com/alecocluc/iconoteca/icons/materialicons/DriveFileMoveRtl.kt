package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.DriveFileMoveRtl: ImageVector
    get() {
        if (_DriveFileMoveRtl != null) {
            return _DriveFileMoveRtl!!
        }
        _DriveFileMoveRtl = ImageVector.Builder(
            name = "DriveFileMoveRtl",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 6f)
                horizontalLineToRelative(-8f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 12f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(5.17f)
                lineToRelative(2f, 2f)
                horizontalLineTo(20f)
                verticalLineToRelative(10f)
                close()
                moveToRelative(-6.59f, -2.41f)
                lineTo(12f, 17f)
                lineToRelative(-4f, -4f)
                lineToRelative(4f, -4f)
                lineToRelative(1.41f, 1.41f)
                lineTo(11.83f, 12f)
                horizontalLineTo(16f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4.17f)
                lineToRelative(1.58f, 1.59f)
                close()
            }
        }.build()
        return _DriveFileMoveRtl!!
    }

@Suppress("ObjectPropertyName")
private var _DriveFileMoveRtl: ImageVector? = null
