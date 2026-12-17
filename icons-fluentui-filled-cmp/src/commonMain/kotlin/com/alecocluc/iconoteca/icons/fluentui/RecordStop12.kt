package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RecordStop12: ImageVector
    get() {
        if (_RecordStop12 != null) {
            return _RecordStop12!!
        }
        _RecordStop12 = ImageVector.Builder(
            name = "RecordStop12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 11f)
                arcTo(5f, 5f, 0f, true, false, 6f, 1f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                close()
                moveTo(5f, 4f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _RecordStop12!!
    }

@Suppress("ObjectPropertyName")
private var _RecordStop12: ImageVector? = null
