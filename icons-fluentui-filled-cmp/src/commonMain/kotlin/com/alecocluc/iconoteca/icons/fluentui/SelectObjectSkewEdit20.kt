package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SelectObjectSkewEdit20: ImageVector
    get() {
        if (_SelectObjectSkewEdit20 != null) {
            return _SelectObjectSkewEdit20!!
        }
        _SelectObjectSkewEdit20 = ImageVector.Builder(
            name = "SelectObjectSkewEdit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveToRelative(-13f, 11f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveToRelative(4f, -11f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
                moveToRelative(3.89f, 0.75f)
                horizontalLineToRelative(4.22f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(9.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 1.5f)
                close()
                moveTo(3.6f, 13f)
                lineTo(5.98f, 6.5f)
                curveToRelative(0.4f, 0.3f, 0.88f, 0.48f, 1.41f, 0.5f)
                lineToRelative(-2.37f, 6.52f)
                curveToRelative(-0.4f, -0.3f, -0.88f, -0.48f, -1.41f, -0.5f)
                close()
                moveToRelative(2.28f, 3.25f)
                horizontalLineTo(9.4f)
                lineToRelative(0.02f, -0.1f)
                curveToRelative(0.12f, -0.46f, 0.34f, -0.9f, 0.65f, -1.26f)
                curveToRelative(0f, -0.05f, 0.02f, -0.1f, 0.03f, -0.14f)
                horizontalLineTo(5.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 1.5f)
                close()
                moveTo(16.39f, 7f)
                lineToRelative(-0.92f, 2.53f)
                lineToRelative(-0.37f, 0.31f)
                lineToRelative(-2.1f, 2.1f)
                lineToRelative(1.98f, -5.45f)
                curveToRelative(0.4f, 0.3f, 0.88f, 0.48f, 1.41f, 0.5f)
                close()
                moveToRelative(-5.41f, 8.38f)
                lineToRelative(4.83f, -4.83f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, 2.64f, 2.64f)
                lineToRelative(-4.83f, 4.83f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -1.02f, 0.58f)
                lineToRelative(-1.5f, 0.37f)
                arcToRelative(0.89f, 0.89f, 0f, false, true, -1.07f, -1.07f)
                lineToRelative(0.37f, -1.5f)
                curveToRelative(0.1f, -0.39f, 0.3f, -0.74f, 0.58f, -1.02f)
                close()
            }
        }.build()
        return _SelectObjectSkewEdit20!!
    }

@Suppress("ObjectPropertyName")
private var _SelectObjectSkewEdit20: ImageVector? = null
