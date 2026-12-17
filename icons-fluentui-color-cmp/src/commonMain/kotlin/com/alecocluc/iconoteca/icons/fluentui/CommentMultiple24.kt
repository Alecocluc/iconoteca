package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CommentMultiple24: ImageVector
    get() {
        if (_CommentMultiple24 != null) {
            return _CommentMultiple24!!
        }
        _CommentMultiple24 = ImageVector.Builder(
            name = "CommentMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFFCD3E1D)),
            ) {
                moveTo(4.5f, 6.75f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(8f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 5.75f, 5.75f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(9f)
                arcTo(4.5f, 4.5f, 0f, false, true, 4.5f, 12f)
                verticalLineTo(6.75f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFAB500), 0.54f to Color(0xFFFE8401), 1f to Color(0xFFFB5937), center = Offset(-1.92f, 1.08f), radius = 30.3872f, tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 9.25f)
                curveTo(2f, 7.45f, 3.46f, 6f, 5.25f, 6f)
                horizontalLineToRelative(10.5f)
                curveTo(17.55f, 6f, 19f, 7.46f, 19f, 9.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-5f)
                lineToRelative(-3.76f, 2.76f)
                curveToRelative(-0.83f, 0.6f, -1.99f, 0.02f, -1.99f, -1f)
                verticalLineToRelative(-1.77f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3f, -3.24f)
                verticalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _CommentMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _CommentMultiple24: ImageVector? = null
