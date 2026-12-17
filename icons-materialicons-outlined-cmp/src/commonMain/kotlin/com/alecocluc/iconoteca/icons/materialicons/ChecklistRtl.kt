package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ChecklistRtl: ImageVector
    get() {
        if (_ChecklistRtl != null) {
            return _ChecklistRtl!!
        }
        _ChecklistRtl = ImageVector.Builder(
            name = "ChecklistRtl",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 7f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(9f)
                verticalLineTo(7f)
                close()
                moveToRelative(0f, 8f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(5.34f, -4f)
                lineTo(12.8f, 7.46f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(4.24f, -4.24f)
                lineTo(22f, 5.34f)
                lineTo(16.34f, 11f)
                close()
                moveToRelative(0f, 8f)
                lineToRelative(-3.54f, -3.54f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(4.24f, -4.24f)
                lineTo(22f, 13.34f)
                lineTo(16.34f, 19f)
                close()
            }
        }.build()
        return _ChecklistRtl!!
    }

@Suppress("ObjectPropertyName")
private var _ChecklistRtl: ImageVector? = null
