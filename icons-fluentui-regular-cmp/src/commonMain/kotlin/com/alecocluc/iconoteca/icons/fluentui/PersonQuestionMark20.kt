package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonQuestionMark20: ImageVector
    get() {
        if (_PersonQuestionMark20 != null) {
            return _PersonQuestionMark20!!
        }
        _PersonQuestionMark20 = ImageVector.Builder(
            name = "PersonQuestionMark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(6f, 6f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(-2f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 9f, 18f)
                curveToRelative(0.41f, 0f, 0.82f, -0.02f, 1.21f, -0.06f)
                arcTo(5.5f, 5.5f, 0f, false, true, 9.6f, 17f)
                arcTo(12f, 12f, 0f, false, true, 9f, 17f)
                arcToRelative(8.16f, 8.16f, 0f, false, true, -4.33f, -1.05f)
                arcTo(3.36f, 3.36f, 0f, false, true, 3f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5.6f)
                curveToRelative(0.18f, -0.36f, 0.4f, -0.7f, 0.66f, -1f)
                horizontalLineTo(4f)
                close()
                moveToRelative(10.5f, 8f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
                moveToRelative(0.62f, -2f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, -1.24f, 0f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 1.24f, 0f)
                close()
                moveToRelative(1.23f, -3.55f)
                curveToRelative(0f, -1.1f, -0.82f, -1.95f, -1.85f, -1.95f)
                curveToRelative(-1.05f, 0f, -1.86f, 0.82f, -1.85f, 1.96f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, -0.01f)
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
                close()
            }
        }.build()
        return _PersonQuestionMark20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonQuestionMark20: ImageVector? = null
