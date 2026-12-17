package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ReadAloud28: ImageVector
    get() {
        if (_ReadAloud28 != null) {
            return _ReadAloud28!!
        }
        _ReadAloud28 = ImageVector.Builder(
            name = "ReadAloud28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.6f, 2.58f)
                arcToRelative(1f, 1f, 0f, false, true, 1.32f, -0.49f)
                arcTo(12.89f, 12.89f, 0f, false, true, 26f, 14.54f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, -0.08f)
                curveToRelative(0.26f, -6.28f, -3.76f, -9.55f, -5.92f, -10.55f)
                arcToRelative(1f, 1f, 0f, false, true, -0.49f, -1.33f)
                close()
                moveToRelative(-5.91f, 2.07f)
                arcToRelative(1f, 1f, 0f, false, false, -1.88f, 0f)
                lineToRelative(-6.75f, 18f)
                arcToRelative(1f, 1f, 0f, false, false, 1.88f, 0.7f)
                lineToRelative(2f, -5.35f)
                horizontalLineToRelative(7.62f)
                lineToRelative(2f, 5.35f)
                arcToRelative(1f, 1f, 0f, false, false, 1.88f, -0.7f)
                lineToRelative(-6.75f, -18f)
                close()
                moveTo(13.8f, 16f)
                horizontalLineTo(7.69f)
                lineToRelative(3.06f, -8.15f)
                lineTo(13.81f, 16f)
                close()
                moveToRelative(4.77f, -9.81f)
                arcToRelative(1f, 1f, 0f, false, false, -1.16f, 1.62f)
                curveToRelative(0.8f, 0.57f, 1.42f, 1.2f, 1.86f, 2f)
                curveToRelative(0.44f, 0.78f, 0.72f, 1.8f, 0.72f, 3.19f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                curveToRelative(0f, -1.68f, -0.34f, -3.04f, -0.97f, -4.17f)
                arcToRelative(8.04f, 8.04f, 0f, false, false, -2.45f, -2.64f)
                close()
            }
        }.build()
        return _ReadAloud28!!
    }

@Suppress("ObjectPropertyName")
private var _ReadAloud28: ImageVector? = null
