package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonQuestionMark16: ImageVector
    get() {
        if (_PersonQuestionMark16 != null) {
            return _PersonQuestionMark16!!
        }
        _PersonQuestionMark16 = ImageVector.Builder(
            name = "PersonQuestionMark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 6f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveTo(5.6f, 8f)
                curveToRelative(-0.16f, 0.32f, -0.3f, 0.65f, -0.4f, 1f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.13f, 0.88f, 2.33f, 2.5f, 2.8f)
                curveToRelative(0.2f, 0.42f, 0.44f, 0.8f, 0.72f, 1.16f)
                curveTo(3.55f, 13.66f, 2f, 11.8f, 2f, 10f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(2.1f)
                close()
                moveToRelative(4.9f, 4.38f)
                arcToRelative(0.63f, 0.63f, 0f, true, false, 0f, 1.25f)
                arcToRelative(0.63f, 0.63f, 0f, false, false, 0f, -1.25f)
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
                moveTo(7f, 1.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.63f, 3.57f)
                curveToRelative(-0.49f, 0.08f, -0.95f, 0.22f, -1.39f, 0.41f)
                arcTo(1.74f, 1.74f, 0f, false, false, 7f, 2.5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0.4f, 3.45f)
                curveToRelative(-0.4f, 0.28f, -0.76f, 0.6f, -1.07f, 0.97f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7f, 1.5f)
                close()
            }
        }.build()
        return _PersonQuestionMark16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonQuestionMark16: ImageVector? = null
