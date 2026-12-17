package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowExportUp24: ImageVector
    get() {
        if (_ArrowExportUp24 != null) {
            return _ArrowExportUp24!!
        }
        _ArrowExportUp24 = ImageVector.Builder(
            name = "ArrowExportUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.7f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 1.4f)
                lineTo(11f, 5.42f)
                verticalLineTo(18f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(5.41f)
                lineToRelative(3.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, -1.42f)
                lineToRelative(-5f, -5f)
                close()
                moveTo(5.26f, 20.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(13.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(5.25f)
                close()
            }
        }.build()
        return _ArrowExportUp24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowExportUp24: ImageVector? = null
