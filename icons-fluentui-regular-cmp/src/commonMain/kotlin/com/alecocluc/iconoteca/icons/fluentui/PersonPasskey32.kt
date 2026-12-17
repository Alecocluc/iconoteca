package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonPasskey32: ImageVector
    get() {
        if (_PersonPasskey32 != null) {
            return _PersonPasskey32!!
        }
        _PersonPasskey32 = ImageVector.Builder(
            name = "PersonPasskey32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 9f)
                arcTo(7f, 7f, 0f, true, true, 9f, 9f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveToRelative(-2f, 0f)
                arcToRelative(5f, 5f, 0f, true, false, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveTo(7.5f, 18f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 16f, 30f)
                curveToRelative(2.72f, 0f, 5.25f, -0.6f, 7.28f, -1.62f)
                verticalLineToRelative(-2.3f)
                lineToRelative(-0.04f, 0.03f)
                arcTo(13.69f, 13.69f, 0f, false, true, 16f, 28f)
                curveToRelative(-2.88f, 0f, -5.43f, -0.74f, -7.24f, -1.9f)
                curveTo(6.94f, 24.96f, 6f, 23.48f, 6f, 22f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(13.41f)
                arcToRelative(5.8f, 5.8f, 0f, false, true, -0.17f, -2f)
                horizontalLineTo(7.5f)
                close()
                moveToRelative(14.53f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 5.76f, 4.81f)
                verticalLineTo(23f)
                lineToRelative(1.47f, 1.47f)
                curveToRelative(0.25f, 0.26f, 0.25f, 0.66f, 0f, 0.91f)
                lineToRelative(-1.47f, 1.48f)
                lineToRelative(1.49f, 1.49f)
                curveToRelative(0.24f, 0.24f, 0.25f, 0.64f, 0.02f, 0.89f)
                lineToRelative(-2.35f, 2.55f)
                arcToRelative(0.64f, 0.64f, 0f, false, true, -0.92f, 0.02f)
                lineToRelative(-1.27f, -1.27f)
                arcToRelative(0.64f, 0.64f, 0f, false, true, -0.19f, -0.45f)
                verticalLineTo(22.56f)
                arcTo(4.51f, 4.51f, 0f, false, true, 22.03f, 18f)
                close()
                moveToRelative(5.6f, -0.62f)
                arcToRelative(1.12f, 1.12f, 0f, true, false, -2.25f, 0f)
                arcToRelative(1.12f, 1.12f, 0f, false, false, 2.25f, 0f)
                close()
            }
        }.build()
        return _PersonPasskey32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPasskey32: ImageVector? = null
