package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonStar28: ImageVector
    get() {
        if (_PersonStar28 != null) {
            return _PersonStar28!!
        }
        _PersonStar28 = ImageVector.Builder(
            name = "PersonStar28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.13f, 24.46f)
                curveToRelative(0.32f, 0.51f, 0.7f, 0.98f, 1.12f, 1.4f)
                curveToRelative(-0.72f, 0.1f, -1.47f, 0.14f, -2.25f, 0.14f)
                curveToRelative(-5.79f, 0f, -10f, -2.57f, -10f, -6.29f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8.5f)
                curveToRelative(-0.35f, 0.46f, -0.64f, 0.96f, -0.88f, 1.5f)
                horizontalLineTo(6f)
                curveToRelative(-0.78f, 0f, -1.42f, 0.6f, -1.5f, 1.36f)
                verticalLineToRelative(0.85f)
                curveToRelative(0f, 2.68f, 3.39f, 4.79f, 8.5f, 4.79f)
                curveToRelative(0.39f, 0f, 0.76f, -0.01f, 1.13f, -0.04f)
                close()
                moveTo(13f, 2f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveToRelative(14f, 17f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-5.79f, -3.96f)
                arcToRelative(0.74f, 0.74f, 0f, false, false, -1.42f, 0f)
                lineToRelative(-0.72f, 2.3f)
                horizontalLineToRelative(-2.32f)
                curveToRelative(-0.73f, 0f, -1.03f, 0.97f, -0.44f, 1.41f)
                lineToRelative(1.88f, 1.42f)
                lineToRelative(-0.72f, 2.3f)
                curveToRelative(-0.23f, 0.72f, 0.57f, 1.32f, 1.16f, 0.88f)
                lineToRelative(1.87f, -1.42f)
                lineToRelative(1.88f, 1.42f)
                curveToRelative(0.58f, 0.44f, 1.38f, -0.16f, 1.15f, -0.88f)
                lineToRelative(-0.72f, -2.3f)
                lineToRelative(1.88f, -1.42f)
                curveToRelative(0.59f, -0.44f, 0.29f, -1.41f, -0.44f, -1.41f)
                horizontalLineToRelative(-2.32f)
                lineToRelative(-0.72f, -2.3f)
                close()
            }
        }.build()
        return _PersonStar28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonStar28: ImageVector? = null
