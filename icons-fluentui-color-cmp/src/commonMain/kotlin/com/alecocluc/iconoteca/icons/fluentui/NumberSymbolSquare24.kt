package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.NumberSymbolSquare24: ImageVector
    get() {
        if (_NumberSymbolSquare24 != null) {
            return _NumberSymbolSquare24!!
        }
        _NumberSymbolSquare24 = ImageVector.Builder(
            name = "NumberSymbolSquare24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.03f to Color(0xFFE67EEA), 0.44f to Color(0xFFAD64D7), 1f to Color(0xFF794DC5), start = Offset(7.39f, 3f), end = Offset(17.26f, 21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFF9DCFA), start = Offset(9.37f, 7.85f), end = Offset(15.82f, 20.21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.9f, 7.51f)
                curveToRelative(0.4f, 0.09f, 0.67f, 0.48f, 0.59f, 0.89f)
                lineToRelative(-0.22f, 1.1f)
                horizontalLineToRelative(2.47f)
                lineToRelative(0.28f, -1.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.47f, 0.3f)
                lineToRelative(-0.22f, 1.1f)
                horizontalLineToRelative(0.98f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.28f)
                lineToRelative(-0.4f, 2f)
                horizontalLineToRelative(1.18f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.48f)
                lineToRelative(-0.28f, 1.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.48f, -0.3f)
                lineToRelative(0.23f, -1.1f)
                horizontalLineToRelative(-2.47f)
                lineToRelative(-0.28f, 1.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.48f, -0.3f)
                lineToRelative(0.23f, -1.1f)
                horizontalLineToRelative(-0.99f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.29f)
                lineToRelative(0.4f, -2f)
                horizontalLineTo(8.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.49f)
                lineToRelative(0.28f, -1.4f)
                curveToRelative(0.08f, -0.4f, 0.47f, -0.67f, 0.88f, -0.59f)
                close()
                moveTo(10.57f, 13f)
                horizontalLineToRelative(2.47f)
                lineToRelative(0.4f, -2f)
                horizontalLineToRelative(-2.47f)
                lineToRelative(-0.4f, 2f)
                close()
            }
        }.build()
        return _NumberSymbolSquare24!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSymbolSquare24: ImageVector? = null
