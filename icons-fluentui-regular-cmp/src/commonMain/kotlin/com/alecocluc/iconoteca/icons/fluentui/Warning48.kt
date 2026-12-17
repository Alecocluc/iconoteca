package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Warning48: ImageVector
    get() {
        if (_Warning48 != null) {
            return _Warning48!!
        }
        _Warning48 = ImageVector.Builder(
            name = "Warning48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.55f, 7.2f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 10.9f, 0f)
                lineTo(43.7f, 32.7f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -5.46f, 9.3f)
                horizontalLineTo(9.76f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -5.46f, -9.3f)
                lineTo(18.55f, 7.2f)
                close()
                moveToRelative(8.73f, 1.22f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -6.55f, 0f)
                lineTo(6.49f, 33.92f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.27f, 5.58f)
                horizontalLineToRelative(28.48f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.28f, -5.58f)
                lineTo(27.28f, 8.42f)
                close()
                moveTo(24f, 30f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
                moveToRelative(0f, -15f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
            }
        }.build()
        return _Warning48!!
    }

@Suppress("ObjectPropertyName")
private var _Warning48: ImageVector? = null
