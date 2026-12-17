package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagQuestionMark32: ImageVector
    get() {
        if (_TagQuestionMark32 != null) {
            return _TagQuestionMark32!!
        }
        _TagQuestionMark32 = ImageVector.Builder(
            name = "TagQuestionMark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.64f, 3.95f)
                curveToRelative(0.6f, -0.6f, 1.43f, -0.95f, 2.3f, -0.95f)
                horizontalLineToRelative(7.81f)
                curveTo(27.55f, 3f, 29f, 4.46f, 29f, 6.25f)
                verticalLineToRelative(7.82f)
                curveToRelative(0f, 0.64f, -0.19f, 1.26f, -0.53f, 1.78f)
                arcToRelative(9f, 9f, 0f, false, false, -12.62f, 12.62f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.08f, -0.42f)
                lineToRelative(-7.81f, -7.82f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineTo(15.64f, 3.95f)
                close()
                moveTo(23f, 11f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(7.5f, 12f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 15f, 0f)
                close()
                moveTo(23f, 29f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(-1.1f, -9f)
                curveToRelative(0.23f, -0.3f, 0.58f, -0.5f, 1.1f, -0.5f)
                curveToRelative(0.57f, 0f, 0.92f, 0.19f, 1.14f, 0.41f)
                curveToRelative(0.22f, 0.24f, 0.36f, 0.61f, 0.36f, 1.09f)
                curveToRelative(0f, 0.64f, -0.3f, 0.93f, -0.89f, 1.49f)
                curveToRelative(-0.59f, 0.55f, -1.36f, 1.3f, -1.36f, 2.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                curveToRelative(0f, -0.8f, 0.35f, -1.16f, 0.89f, -1.67f)
                lineToRelative(0.07f, -0.07f)
                curveTo(25.25f, 23f, 26f, 22.3f, 26f, 21f)
                curveToRelative(0f, -0.77f, -0.23f, -1.53f, -0.76f, -2.1f)
                arcTo(2.95f, 2.95f, 0f, false, false, 23f, 18f)
                curveToRelative(-0.98f, 0f, -1.76f, 0.42f, -2.27f, 1.06f)
                curveToRelative(-0.5f, 0.63f, -0.73f, 1.43f, -0.73f, 2.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                curveToRelative(0f, -0.49f, 0.15f, -0.94f, 0.4f, -1.25f)
                close()
            }
        }.build()
        return _TagQuestionMark32!!
    }

@Suppress("ObjectPropertyName")
private var _TagQuestionMark32: ImageVector? = null
