package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Status20: ImageVector
    get() {
        if (_Status20 != null) {
            return _Status20!!
        }
        _Status20 = ImageVector.Builder(
            name = "Status20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.35f, 2.65f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, -3.7f, 0f)
                lineToRelative(-5.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.14f, 0.23f)
                lineToRelative(-1f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.61f, 0.6f)
                lineToRelative(4f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.23f, -0.13f)
                lineToRelative(5.5f, -5.5f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, 0f, -3.7f)
                close()
                moveToRelative(-3f, 0.7f)
                arcToRelative(1.62f, 1.62f, 0f, false, true, 2.3f, 2.3f)
                lineToRelative(-5.4f, 5.4f)
                lineToRelative(-3.06f, 0.76f)
                lineToRelative(0.76f, -3.05f)
                lineToRelative(5.4f, -5.4f)
                close()
                moveTo(10f, 4f)
                curveToRelative(0.28f, 0f, 0.55f, 0.02f, 0.82f, 0.06f)
                lineToRelative(0.86f, -0.86f)
                arcTo(7.02f, 7.02f, 0f, false, false, 3f, 10f)
                arcToRelative(7f, 7f, 0f, true, false, 13.8f, -1.68f)
                lineToRelative(-0.86f, 0.86f)
                arcTo(6f, 6f, 0f, true, true, 10f, 4f)
                close()
            }
        }.build()
        return _Status20!!
    }

@Suppress("ObjectPropertyName")
private var _Status20: ImageVector? = null
