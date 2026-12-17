package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GridCircles28: ImageVector
    get() {
        if (_GridCircles28 != null) {
            return _GridCircles28!!
        }
        _GridCircles28 = ImageVector.Builder(
            name = "GridCircles28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 8f)
                arcTo(5f, 5f, 0f, true, false, 3f, 8f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveToRelative(-1.88f, 0f)
                arcToRelative(3.12f, 3.12f, 0f, true, true, -6.24f, 0f)
                arcToRelative(3.12f, 3.12f, 0f, false, true, 6.25f, 0f)
                close()
                moveTo(25f, 8f)
                arcToRelative(5f, 5f, 0f, true, false, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveToRelative(-1.88f, 0f)
                arcToRelative(3.12f, 3.12f, 0f, true, true, -6.24f, 0f)
                arcToRelative(3.12f, 3.12f, 0f, false, true, 6.25f, 0f)
                close()
                moveTo(8f, 25f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, -10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 10f)
                close()
                moveToRelative(0f, -1.88f)
                arcToRelative(3.12f, 3.12f, 0f, true, false, 0f, -6.24f)
                arcToRelative(3.12f, 3.12f, 0f, false, false, 0f, 6.25f)
                close()
                moveTo(25f, 20f)
                arcToRelative(5f, 5f, 0f, true, false, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveToRelative(-1.88f, 0f)
                arcToRelative(3.12f, 3.12f, 0f, true, true, -6.24f, 0f)
                arcToRelative(3.12f, 3.12f, 0f, false, true, 6.25f, 0f)
                close()
            }
        }.build()
        return _GridCircles28!!
    }

@Suppress("ObjectPropertyName")
private var _GridCircles28: ImageVector? = null
