package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ReadingList20: ImageVector
    get() {
        if (_ReadingList20 != null) {
            return _ReadingList20!!
        }
        _ReadingList20 = ImageVector.Builder(
            name = "ReadingList20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.3f, -0.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.82f, -0.55f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, -1.74f, 3.5f)
                horizontalLineTo(15.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.06f, 0f)
                arcTo(1.25f, 1.25f, 0f, false, true, 3f, 6.25f)
                close()
                moveTo(8.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(-3f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-12f)
                close()
                moveTo(2f, 13f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-12f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 13f)
                close()
                moveToRelative(3.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(12f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-12f)
                close()
            }
        }.build()
        return _ReadingList20!!
    }

@Suppress("ObjectPropertyName")
private var _ReadingList20: ImageVector? = null
