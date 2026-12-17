package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudArrowRight16: ImageVector
    get() {
        if (_CloudArrowRight16 != null) {
            return _CloudArrowRight16!!
        }
        _CloudArrowRight16 = ImageVector.Builder(
            name = "CloudArrowRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(4f, 4f, 0f, false, false, -3.97f, 3.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0.22f, 6.5f)
                horizontalLineToRelative(0.96f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 6.7f, -6.82f)
                arcTo(4f, 4f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(2.5f, 4f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveToRelative(2.35f, 4.85f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(11.29f, 11f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.14f, 0.35f)
                close()
            }
        }.build()
        return _CloudArrowRight16!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArrowRight16: ImageVector? = null
