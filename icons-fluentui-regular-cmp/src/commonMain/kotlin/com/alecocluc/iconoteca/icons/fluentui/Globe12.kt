package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Globe12: ImageVector
    get() {
        if (_Globe12 != null) {
            return _Globe12!!
        }
        _Globe12 = ImageVector.Builder(
            name = "Globe12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 6f)
                arcTo(5f, 5f, 0f, true, false, 1f, 6f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveToRelative(-6.99f, 0.5f)
                curveToRelative(0.05f, 1.3f, 0.3f, 2.47f, 0.68f, 3.28f)
                arcTo(4f, 4f, 0f, false, true, 2.03f, 6.5f)
                horizontalLineToRelative(1.98f)
                close()
                moveToRelative(1f, 0f)
                horizontalLineTo(7f)
                arcToRelative(8.4f, 8.4f, 0f, false, true, -0.5f, 2.66f)
                arcToRelative(2.45f, 2.45f, 0f, false, true, -0.49f, 0.81f)
                arcToRelative(2.45f, 2.45f, 0f, false, true, -0.49f, -0.8f)
                arcToRelative(8.4f, 8.4f, 0f, false, true, -0.5f, -2.67f)
                close()
                moveTo(7f, 5.5f)
                horizontalLineTo(5f)
                curveToRelative(0.05f, -1.08f, 0.24f, -2f, 0.5f, -2.66f)
                arcTo(2.45f, 2.45f, 0f, false, true, 6f, 2.03f)
                lineToRelative(0.05f, 0.05f)
                curveToRelative(0.13f, 0.13f, 0.28f, 0.37f, 0.44f, 0.76f)
                curveToRelative(0.26f, 0.66f, 0.45f, 1.58f, 0.5f, 2.66f)
                close()
                moveToRelative(1f, 1f)
                horizontalLineToRelative(1.98f)
                arcTo(4f, 4f, 0f, false, true, 7.3f, 9.78f)
                curveToRelative(0.37f, -0.81f, 0.63f, -1.97f, 0.68f, -3.28f)
                close()
                moveToRelative(1.98f, -1f)
                horizontalLineTo(7.99f)
                arcToRelative(8.96f, 8.96f, 0f, false, false, -0.68f, -3.28f)
                arcTo(4f, 4f, 0f, false, true, 9.97f, 5.5f)
                close()
                moveTo(4f, 5.5f)
                horizontalLineTo(2.03f)
                arcTo(4f, 4f, 0f, false, true, 4.7f, 2.22f)
                arcToRelative(8.96f, 8.96f, 0f, false, false, -0.68f, 3.28f)
                close()
            }
        }.build()
        return _Globe12!!
    }

@Suppress("ObjectPropertyName")
private var _Globe12: ImageVector? = null
