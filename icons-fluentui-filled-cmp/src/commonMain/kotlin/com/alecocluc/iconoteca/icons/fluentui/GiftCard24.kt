package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GiftCard24: ImageVector
    get() {
        if (_GiftCard24 != null) {
            return _GiftCard24!!
        }
        _GiftCard24 = ImageVector.Builder(
            name = "GiftCard24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 19f)
                horizontalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-4.5f)
                horizontalLineTo(10.56f)
                lineToRelative(1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(9.5f, 12.56f)
                verticalLineTo(19f)
                close()
                moveTo(8f, 10f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, 1f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(1.5f, -1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, false, -1f, -1f)
                close()
                moveToRelative(0f, -2.3f)
                verticalLineTo(4f)
                horizontalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-9.2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.3f, -3.5f)
                curveToRelative(-0.36f, 0f, -0.7f, 0.07f, -1f, 0.2f)
                close()
                moveTo(8f, 4f)
                verticalLineToRelative(2.7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 9f)
                curveToRelative(0f, 0.36f, 0.07f, 0.7f, 0.2f, 1f)
                horizontalLineTo(2f)
                verticalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(0f, 8.56f)
                verticalLineTo(19f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-4.5f)
                horizontalLineToRelative(4.94f)
                lineToRelative(-1.72f, 1.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineTo(8f, 12.56f)
                close()
            }
        }.build()
        return _GiftCard24!!
    }

@Suppress("ObjectPropertyName")
private var _GiftCard24: ImageVector? = null
