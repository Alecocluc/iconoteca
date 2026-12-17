package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowExportRtl20: ImageVector
    get() {
        if (_ArrowExportRtl20 != null) {
            return _ArrowExportRtl20!!
        }
        _ArrowExportRtl20 = ImageVector.Builder(
            name = "ArrowExportRtl20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.25f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(11f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-11f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveTo(15f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(4.06f)
                lineToRelative(2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-4f, 4f)
                arcToRelative(0.76f, 0.76f, 0f, false, false, -0.22f, 0.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.22f, 0.53f)
                lineToRelative(4f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-2.72f, -2.72f)
                horizontalLineToRelative(10.19f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _ArrowExportRtl20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowExportRtl20: ImageVector? = null
