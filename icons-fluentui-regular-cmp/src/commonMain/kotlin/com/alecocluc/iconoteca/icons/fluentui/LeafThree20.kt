package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LeafThree20: ImageVector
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
                moveTo(16f, 7f)
                curveToRelative(0f, 0.34f, -0.03f, 0.68f, -0.1f, 1f)
                horizontalLineToRelative(0.76f)
                curveTo(17.4f, 8f, 18f, 8.6f, 18f, 9.34f)
                verticalLineTo(13f)
                arcToRelative(5f, 5f, 0f, false, true, -8.16f, 3.87f)
                lineToRelative(-0.99f, 0.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(0.98f, -0.99f)
                arcToRelative(5f, 5f, 0f, false, true, -0.79f, -1.34f)
                arcTo(5f, 5f, 0f, false, true, 2f, 10f)
                verticalLineTo(6.34f)
                curveTo(2f, 5.6f, 2.6f, 5f, 3.34f, 5f)
                horizontalLineToRelative(3.08f)
                arcTo(5f, 5f, 0f, false, true, 11f, 2f)
                horizontalLineToRelative(3.66f)
                curveTo(15.4f, 2f, 16f, 2.6f, 16f, 3.34f)
                verticalLineTo(7f)
                close()
                moveTo(7.52f, 5.03f)
                arcToRelative(5f, 5f, 0f, false, true, 4.14f, 3.15f)
                arcTo(5f, 5f, 0f, false, true, 13f, 8f)
                horizontalLineToRelative(1.87f)
                arcTo(4f, 4f, 0f, false, false, 15f, 7f)
                verticalLineTo(3.34f)
                arcToRelative(0.34f, 0.34f, 0f, false, false, -0.34f, -0.34f)
                horizontalLineTo(11f)
                arcToRelative(4f, 4f, 0f, false, false, -3.48f, 2.03f)
                close()
                moveToRelative(3.03f, 11.13f)
                arcTo(4f, 4f, 0f, false, false, 17f, 13f)
                verticalLineTo(9.34f)
                arcToRelative(0.34f, 0.34f, 0f, false, false, -0.34f, -0.34f)
                horizontalLineTo(13f)
                arcToRelative(4f, 4f, 0f, false, false, -3.16f, 6.45f)
                lineToRelative(3.3f, -3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.71f, 0.7f)
                lineToRelative(-3.3f, 3.31f)
                close()
                moveTo(8f, 13f)
                curveToRelative(0f, -0.4f, 0.05f, -0.79f, 0.13f, -1.16f)
                lineTo(5.65f, 9.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(2.16f, 2.15f)
                arcToRelative(5.02f, 5.02f, 0f, false, true, 2.22f, -2.25f)
                arcTo(4f, 4f, 0f, false, false, 7f, 6f)
                horizontalLineTo(3.34f)
                arcToRelative(0.34f, 0.34f, 0f, false, false, -0.34f, 0.34f)
                verticalLineTo(10f)
                arcToRelative(4f, 4f, 0f, false, false, 5.07f, 3.85f)
                arcTo(5.03f, 5.03f, 0f, false, true, 8f, 13f)
                close()
            }
        }.build()
        return _LeafThree20!!
    }

@Suppress("ObjectPropertyName")
private var _LeafThree20: ImageVector? = null
