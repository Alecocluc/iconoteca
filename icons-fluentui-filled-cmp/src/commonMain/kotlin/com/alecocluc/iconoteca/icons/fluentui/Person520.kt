package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Person520: ImageVector
    get() {
        if (_Person520 != null) {
            return _Person520!!
        }
        _Person520 = ImageVector.Builder(
            name = "Person520",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(-3f, 7f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(7.59f)
                lineToRelative(-0.07f, 0.25f)
                lineToRelative(-0.5f, 3f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13.48f, 16f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.44f, 1.83f)
                curveToRelative(-0.65f, 0.11f, -1.34f, 0.17f, -2.04f, 0.17f)
                arcToRelative(9.14f, 9.14f, 0f, false, true, -4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, true, 3f, 13f)
                close()
                moveToRelative(11f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.42f)
                lineToRelative(-0.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.57f, 0.58f)
                lineToRelative(0.08f, -0.02f)
                lineToRelative(0.21f, -0.02f)
                arcToRelative(130.74f, 130.74f, 0f, false, true, 1.74f, -0.2f)
                lineToRelative(0.02f, -0.01f)
                arcToRelative(1.63f, 1.63f, 0f, false, true, 0f, 3.25f)
                curveToRelative(-0.3f, 0f, -0.66f, -0.08f, -1f, -0.23f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, -0.7f, -0.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.84f, 0.54f)
                curveToRelative(0.26f, 0.41f, 0.7f, 0.71f, 1.13f, 0.91f)
                curveToRelative(0.45f, 0.2f, 0.96f, 0.32f, 1.41f, 0.32f)
                arcToRelative(2.63f, 2.63f, 0f, true, false, -0.48f, -5.2f)
                arcToRelative(59.76f, 59.76f, 0f, false, false, -1.04f, 0.12f)
                lineToRelative(0.32f, -1.92f)
                horizontalLineToRelative(3.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(14f)
                close()
            }
        }.build()
        return _Person520!!
    }

@Suppress("ObjectPropertyName")
private var _Person520: ImageVector? = null
