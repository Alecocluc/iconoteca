package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RecordStop32: ImageVector
    get() {
        if (_RecordStop32 != null) {
            return _RecordStop32!!
        }
        _RecordStop32 = ImageVector.Builder(
            name = "RecordStop32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, 28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, -28f, 0f)
                close()
                moveToRelative(8f, -4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-8f)
                close()
            }
        }.build()
        return _RecordStop32!!
    }

@Suppress("ObjectPropertyName")
private var _RecordStop32: ImageVector? = null
