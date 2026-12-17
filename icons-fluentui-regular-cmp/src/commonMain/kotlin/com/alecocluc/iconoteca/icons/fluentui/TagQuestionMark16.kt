package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TagQuestionMark16: ImageVector
    get() {
        if (_TagQuestionMark16 != null) {
            return _TagQuestionMark16!!
        }
        _TagQuestionMark16 = ImageVector.Builder(
            name = "TagQuestionMark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.27f, 4.66f)
                curveToRelative(0.3f, 0.3f, 0.78f, 0.3f, 1.09f, 0f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.78f, 0f, -1.08f)
                arcToRelative(0.77f, 0.77f, 0f, false, false, -1.1f, 0f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.78f, 0f, 1.08f)
                close()
                moveTo(1.53f, 6.33f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.83f)
                lineToRelative(3.31f, 3.29f)
                curveToRelative(0.21f, 0.2f, 0.45f, 0.36f, 0.71f, 0.45f)
                arcToRelative(5.46f, 5.46f, 0f, false, true, -0.5f, -1.66f)
                lineToRelative(-2.8f, -2.79f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.41f)
                lineTo(7f, 2.3f)
                curveToRelative(0.18f, -0.19f, 0.44f, -0.3f, 0.7f, -0.3f)
                lineTo(10.98f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2.2f)
                curveToRelative(0.34f, 0.1f, 0.68f, 0.23f, 1f, 0.39f)
                lineTo(13f, 3.02f)
                arcTo(2f, 2f, 0f, false, false, 10.97f, 1f)
                lineToRelative(-3.26f, 0.01f)
                curveToRelative(-0.53f, 0f, -1.04f, 0.22f, -1.42f, 0.59f)
                lineTo(1.53f, 6.33f)
                close()
                moveTo(15f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.5f, 1.88f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, 1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, -1.25f)
                close()
                moveToRelative(0f, -4.88f)
                curveToRelative(-1.05f, 0f, -1.86f, 0.82f, -1.85f, 1.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, -0.01f)
                curveToRelative(0f, -0.58f, 0.36f, -0.95f, 0.85f, -0.95f)
                curveToRelative(0.47f, 0f, 0.85f, 0.4f, 0.85f, 0.95f)
                curveToRelative(0f, 0.2f, -0.07f, 0.32f, -0.36f, 0.55f)
                lineToRelative(-0.27f, 0.21f)
                curveToRelative(-0.51f, 0.4f, -0.72f, 0.72f, -0.72f, 1.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0.09f)
                verticalLineToRelative(-0.16f)
                curveToRelative(0.02f, -0.14f, 0.1f, -0.25f, 0.35f, -0.44f)
                lineToRelative(0.28f, -0.22f)
                curveToRelative(0.5f, -0.4f, 0.72f, -0.73f, 0.72f, -1.32f)
                curveToRelative(0f, -1.1f, -0.82f, -1.95f, -1.85f, -1.95f)
                close()
            }
        }.build()
        return _TagQuestionMark16!!
    }

@Suppress("ObjectPropertyName")
private var _TagQuestionMark16: ImageVector? = null
