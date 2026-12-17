package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Connected24: ImageVector
    get() {
        if (_Connected24 != null) {
            return _Connected24!!
        }
        _Connected24 = ImageVector.Builder(
            name = "Connected24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 2f)
                arcToRelative(3f, 3f, 0f, true, true, -1.52f, 5.58f)
                lineToRelative(-2.9f, 2.9f)
                arcToRelative(2.98f, 2.98f, 0f, false, true, 0f, 3.04f)
                lineToRelative(2.9f, 2.9f)
                arcToRelative(3f, 3f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-2.9f, -2.9f)
                arcToRelative(2.98f, 2.98f, 0f, false, true, -3.04f, 0f)
                lineToRelative(-2.9f, 2.9f)
                arcToRelative(3f, 3f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(2.9f, -2.9f)
                arcToRelative(2.98f, 2.98f, 0f, false, true, 0f, -3.04f)
                lineToRelative(-2.9f, -2.9f)
                arcToRelative(3f, 3f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(2.9f, 2.9f)
                arcToRelative(2.98f, 2.98f, 0f, false, true, 3.04f, 0f)
                lineToRelative(2.9f, -2.9f)
                arcTo(3f, 3f, 0f, false, true, 19f, 2f)
                close()
                moveTo(5f, 17.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(14f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(-7f, -7f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(-7f, -7f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(14f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _Connected24!!
    }

@Suppress("ObjectPropertyName")
private var _Connected24: ImageVector? = null
