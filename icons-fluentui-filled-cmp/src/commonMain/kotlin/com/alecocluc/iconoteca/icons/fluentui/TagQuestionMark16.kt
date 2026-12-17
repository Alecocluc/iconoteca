package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagQuestionMark16: ImageVector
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
                moveTo(1.53f, 6.33f)
                lineTo(6.3f, 1.6f)
                curveToRelative(0.38f, -0.37f, 0.89f, -0.58f, 1.42f, -0.59f)
                lineTo(10.97f, 1f)
                arcTo(2f, 2f, 0f, false, true, 13f, 3.01f)
                lineToRelative(-0.02f, 2.58f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -7.43f, 7.31f)
                arcToRelative(2f, 2f, 0f, false, true, -0.7f, -0.46f)
                lineTo(1.52f, 9.16f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                close()
                moveToRelative(7.73f, -1.67f)
                curveToRelative(0.3f, 0.3f, 0.8f, 0.3f, 1.1f, 0f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.78f, 0f, -1.08f)
                arcToRelative(0.77f, 0.77f, 0f, false, false, -1.1f, 0f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.78f, 0f, 1.08f)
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
