package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ReadingList24: ImageVector
    get() {
        if (_ReadingList24 != null) {
            return _ReadingList24!!
        }
        _ReadingList24 = ImageVector.Builder(
            name = "ReadingList24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 18f)
                horizontalLineToRelative(13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(7f)
                close()
                moveToRelative(10f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(17f)
                close()
                moveToRelative(3f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(20f)
                close()
                moveTo(6f, 5f)
                curveToRelative(1.13f, 0f, 2.13f, 0.69f, 2.55f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.35f, 0.65f)
                lineToRelative(-0.04f, -0.09f)
                arcTo(1.25f, 1.25f, 0f, true, false, 6f, 9f)
                horizontalLineToRelative(11.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(6f)
                arcTo(2.75f, 2.75f, 0f, false, true, 6f, 5f)
                close()
                moveToRelative(14f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(20f)
                close()
            }
        }.build()
        return _ReadingList24!!
    }

@Suppress("ObjectPropertyName")
private var _ReadingList24: ImageVector? = null
