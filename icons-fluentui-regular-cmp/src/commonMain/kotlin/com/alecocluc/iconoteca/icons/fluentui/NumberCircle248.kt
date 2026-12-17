package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle248: ImageVector
    get() {
        if (_NumberCircle248 != null) {
            return _NumberCircle248!!
        }
        _NumberCircle248 = ImageVector.Builder(
            name = "NumberCircle248",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 24f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, 35f, 0f)
                arcToRelative(17.5f, 17.5f, 0f, false, true, -35f, 0f)
                close()
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -40f)
                close()
                moveToRelative(-4f, 13.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2f, -1.5f)
                arcToRelative(3.22f, 3.22f, 0f, false, true, 0.13f, -0.16f)
                lineToRelative(0.31f, -0.34f)
                curveToRelative(0.27f, -0.28f, 0.65f, -0.65f, 1.15f, -1.01f)
                curveToRelative(1f, -0.73f, 2.5f, -1.49f, 4.4f, -1.49f)
                curveToRelative(3.46f, 0f, 6.26f, 2.8f, 6.26f, 6.25f)
                arcToRelative(5.8f, 5.8f, 0f, false, true, -1.96f, 4.43f)
                curveToRelative(-0.89f, 0.83f, -2.03f, 1.5f, -3.06f, 2.1f)
                lineToRelative(-0.59f, 0.35f)
                arcToRelative(11f, 11f, 0f, false, false, -3.1f, 2.47f)
                arcToRelative(5.87f, 5.87f, 0f, false, false, -1.2f, 2.9f)
                horizontalLineTo(29f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(19f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                curveToRelative(0f, -2.45f, 0.71f, -4.28f, 1.83f, -5.7f)
                arcTo(13.4f, 13.4f, 0f, false, true, 23.36f, 24f)
                lineToRelative(0.67f, -0.4f)
                curveToRelative(1.03f, -0.6f, 1.88f, -1.11f, 2.55f, -1.74f)
                arcToRelative(3.3f, 3.3f, 0f, false, false, 1.17f, -2.6f)
                arcTo(3.75f, 3.75f, 0f, false, false, 24f, 15.5f)
                curveToRelative(-1.22f, 0f, -2.21f, 0.49f, -2.93f, 1.01f)
                arcToRelative(6.17f, 6.17f, 0f, false, false, -1.06f, 0.99f)
                close()
                moveToRelative(0f, 0f)
                close()
            }
        }.build()
        return _NumberCircle248!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle248: ImageVector? = null
