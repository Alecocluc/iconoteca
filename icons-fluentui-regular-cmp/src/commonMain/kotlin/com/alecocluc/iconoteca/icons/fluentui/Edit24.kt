package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Edit24: ImageVector
    get() {
        if (_Edit24 != null) {
            return _Edit24!!
        }
        _Edit24 = ImageVector.Builder(
            name = "Edit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.95f, 3.05f)
                arcToRelative(3.58f, 3.58f, 0f, false, false, -5.06f, 0f)
                lineTo(3.94f, 15f)
                curveToRelative(-0.4f, 0.4f, -0.7f, 0.92f, -0.82f, 1.48f)
                lineToRelative(-1.1f, 4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.9f, 0.9f)
                lineToRelative(4.6f, -1.1f)
                arcTo(3.1f, 3.1f, 0f, false, false, 9f, 20.07f)
                lineTo(20.95f, 8.11f)
                arcToRelative(3.58f, 3.58f, 0f, false, false, 0f, -5.06f)
                close()
                moveToRelative(-4f, 1.06f)
                arcToRelative(2.08f, 2.08f, 0f, true, true, 2.94f, 2.94f)
                lineToRelative(-0.89f, 0.89f)
                lineTo(16.06f, 5f)
                lineToRelative(0.9f, -0.9f)
                close()
                moveTo(15f, 6.06f)
                lineTo(17.94f, 9f)
                lineToRelative(-10f, 10f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, -0.76f, 0.43f)
                lineToRelative(-3.42f, 0.8f)
                lineToRelative(0.82f, -3.4f)
                curveToRelative(0.06f, -0.3f, 0.21f, -0.56f, 0.42f, -0.77f)
                lineToRelative(10f, -10f)
                close()
            }
        }.build()
        return _Edit24!!
    }

@Suppress("ObjectPropertyName")
private var _Edit24: ImageVector? = null
