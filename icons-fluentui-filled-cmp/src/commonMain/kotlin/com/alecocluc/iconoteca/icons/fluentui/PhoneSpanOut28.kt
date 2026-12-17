package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhoneSpanOut28: ImageVector
    get() {
        if (_PhoneSpanOut28 != null) {
            return _PhoneSpanOut28!!
        }
        _PhoneSpanOut28 = ImageVector.Builder(
            name = "PhoneSpanOut28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 2f)
                arcTo(2.75f, 2.75f, 0f, false, false, 6f, 4.75f)
                verticalLineToRelative(4.88f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 2.87f, 2.87f)
                horizontalLineToRelative(1.38f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, 4.5f)
                horizontalLineTo(8.87f)
                arcTo(2.25f, 2.25f, 0f, false, true, 6f, 19.87f)
                verticalLineToRelative(3.38f)
                arcTo(2.75f, 2.75f, 0f, false, false, 8.75f, 26f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22f, 23.25f)
                verticalLineToRelative(-3.38f)
                arcTo(2.25f, 2.25f, 0f, false, true, 19.13f, 17f)
                horizontalLineToRelative(-1.38f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                horizontalLineToRelative(1.38f)
                arcTo(2.25f, 2.25f, 0f, false, true, 22f, 9.63f)
                verticalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 19.25f, 2f)
                horizontalLineTo(8.75f)
                close()
                moveTo(6.22f, 18.28f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                lineToRelative(3f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineTo(5.56f, 14f)
                horizontalLineToRelative(4.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(5.56f)
                lineToRelative(1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                close()
                moveToRelative(15.56f, -7.06f)
                lineToRelative(3f, 3f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(1.72f, -1.72f)
                horizontalLineToRelative(-4.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(4.69f)
                lineToRelative(-1.72f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                close()
            }
        }.build()
        return _PhoneSpanOut28!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneSpanOut28: ImageVector? = null
