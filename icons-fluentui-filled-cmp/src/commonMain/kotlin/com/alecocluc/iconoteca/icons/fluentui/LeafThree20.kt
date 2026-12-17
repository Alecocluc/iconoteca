package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LeafThree20: ImageVector
    get() {
        if (_LeafThree20 != null) {
            return _LeafThree20!!
        }
        _LeafThree20 = ImageVector.Builder(
            name = "LeafThree20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 2f)
                arcToRelative(5f, 5f, 0f, false, false, -4f, 2f)
                arcToRelative(6f, 6f, 0f, false, true, 5.23f, 3.05f)
                curveToRelative(0.25f, -0.03f, 0.5f, -0.05f, 0.77f, -0.05f)
                horizontalLineToRelative(3f)
                verticalLineTo(3.34f)
                curveTo(16f, 2.6f, 15.4f, 2f, 14.66f, 2f)
                horizontalLineTo(11f)
                close()
                moveTo(7.34f, 14.99f)
                lineTo(7f, 15f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                verticalLineTo(6.34f)
                curveTo(2f, 5.6f, 2.6f, 5f, 3.34f, 5f)
                horizontalLineTo(7f)
                arcToRelative(5f, 5f, 0f, false, true, 4.2f, 2.28f)
                arcToRelative(6.02f, 6.02f, 0f, false, false, -3.43f, 2.78f)
                lineTo(6.35f, 8.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.68f, 1.69f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 3.95f)
                close()
                moveTo(8f, 13f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                horizontalLineToRelative(3.66f)
                curveTo(17.4f, 8f, 18f, 8.6f, 18f, 9.34f)
                verticalLineTo(13f)
                arcToRelative(5f, 5f, 0f, false, true, -8.16f, 3.87f)
                lineToRelative(-0.99f, 0.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(0.98f, -0.99f)
                arcTo(4.98f, 4.98f, 0f, false, true, 8f, 13f)
                close()
                moveToRelative(2.55f, 3.16f)
                lineToRelative(3.3f, -3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.71f)
                lineToRelative(-3.31f, 3.3f)
                curveToRelative(0.2f, 0.27f, 0.44f, 0.5f, 0.7f, 0.71f)
                close()
            }
        }.build()
        return _LeafThree20!!
    }

@Suppress("ObjectPropertyName")
private var _LeafThree20: ImageVector? = null
