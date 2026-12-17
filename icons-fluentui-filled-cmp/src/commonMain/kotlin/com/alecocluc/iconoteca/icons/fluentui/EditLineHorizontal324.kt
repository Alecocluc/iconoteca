package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EditLineHorizontal324: ImageVector
    get() {
        if (_EditLineHorizontal324 != null) {
            return _EditLineHorizontal324!!
        }
        _EditLineHorizontal324 = ImageVector.Builder(
            name = "EditLineHorizontal324",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.95f, 3.05f)
                arcToRelative(3.58f, 3.58f, 0f, false, false, -5.06f, 0f)
                lineToRelative(-0.9f, 0.89f)
                lineTo(20.07f, 9f)
                lineToRelative(0.9f, -0.9f)
                arcToRelative(3.58f, 3.58f, 0f, false, false, 0f, -5.05f)
                close()
                moveTo(3.95f, 15f)
                lineToRelative(9.99f, -10f)
                lineTo(19f, 10.06f)
                lineToRelative(-10f, 10f)
                curveToRelative(-0.4f, 0.4f, -0.92f, 0.7f, -1.48f, 0.83f)
                lineToRelative(-4.6f, 1.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.9f, -0.91f)
                lineToRelative(1.1f, -4.6f)
                arcTo(3.1f, 3.1f, 0f, false, true, 3.94f, 15f)
                close()
                moveTo(2.74f, 3f)
                horizontalLineToRelative(11.78f)
                lineToRelative(-1.5f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(7.78f)
                lineToRelative(-1.5f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(3.78f)
                lineToRelative(-1.5f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _EditLineHorizontal324!!
    }

@Suppress("ObjectPropertyName")
private var _EditLineHorizontal324: ImageVector? = null
