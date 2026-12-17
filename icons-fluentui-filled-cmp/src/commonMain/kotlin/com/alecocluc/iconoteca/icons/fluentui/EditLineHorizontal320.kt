package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EditLineHorizontal320: ImageVector
    get() {
        if (_EditLineHorizontal320 != null) {
            return _EditLineHorizontal320!!
        }
        _EditLineHorizontal320 = ImageVector.Builder(
            name = "EditLineHorizontal320",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.18f, 2.93f)
                arcToRelative(2.97f, 2.97f, 0f, false, false, -4.26f, -0.06f)
                lineToRelative(-0.67f, 0.67f)
                lineToRelative(4.2f, 4.2f)
                lineToRelative(0.68f, -0.66f)
                arcToRelative(2.97f, 2.97f, 0f, false, false, 0.05f, -4.15f)
                close()
                moveTo(3.55f, 12.25f)
                lineToRelative(8f, -8f)
                lineToRelative(4.2f, 4.2f)
                lineToRelative(-7.98f, 7.99f)
                curveToRelative(-0.34f, 0.34f, -0.77f, 0.57f, -1.24f, 0.68f)
                lineToRelative(-3.92f, 0.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.6f)
                lineToRelative(0.88f, -3.95f)
                curveToRelative(0.1f, -0.45f, 0.33f, -0.86f, 0.66f, -1.2f)
                close()
                moveTo(2.5f, 3f)
                horizontalLineToRelative(8.88f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(5.88f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(2.88f)
                lineToRelative(-1f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _EditLineHorizontal320!!
    }

@Suppress("ObjectPropertyName")
private var _EditLineHorizontal320: ImageVector? = null
