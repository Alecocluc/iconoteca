package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowExportRtl24: ImageVector
    get() {
        if (_ArrowExportRtl24 != null) {
            return _ArrowExportRtl24!!
        }
        _ArrowExportRtl24 = ImageVector.Builder(
            name = "ArrowExportRtl24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.25f, 4.5f)
                curveToRelative(-0.38f, 0f, -0.7f, 0.29f, -0.75f, 0.65f)
                verticalLineToRelative(13.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.49f, 0.1f)
                verticalLineTo(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.74f, -0.75f)
                close()
                moveTo(8.79f, 6.4f)
                lineToRelative(-0.09f, -0.1f)
                arcToRelative(1f, 1f, 0f, false, false, -1.32f, -0.08f)
                lineToRelative(-0.1f, 0.08f)
                lineToRelative(-4.99f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.08f, 1.32f)
                lineToRelative(0.08f, 0.1f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.5f, -1.32f)
                lineToRelative(-0.09f, -0.1f)
                lineTo(5.42f, 13f)
                horizontalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, false, 0.99f, -0.88f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, false, -0.88f, -1f)
                horizontalLineTo(5.41f)
                lineToRelative(3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, 0.08f, -1.31f)
                lineToRelative(-0.09f, -0.1f)
                lineToRelative(0.09f, 0.1f)
                close()
            }
        }.build()
        return _ArrowExportRtl24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowExportRtl24: ImageVector? = null
