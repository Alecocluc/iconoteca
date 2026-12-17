package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonQuestionMark20: ImageVector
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
                moveTo(14.5f, 19f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(0.62f, -2f)
                arcToRelative(0.62f, 0.62f, 0f, true, true, -1.24f, 0f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, 1.24f, 0f)
                close()
                moveToRelative(1.23f, -3.55f)
                curveToRelative(0f, 0.59f, -0.21f, 0.91f, -0.72f, 1.32f)
                lineToRelative(-0.28f, 0.22f)
                curveToRelative(-0.25f, 0.19f, -0.33f, 0.3f, -0.35f, 0.44f)
                verticalLineToRelative(0.16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, -0.09f)
                curveToRelative(0f, -0.57f, 0.21f, -0.88f, 0.72f, -1.29f)
                lineToRelative(0.27f, -0.21f)
                curveToRelative(0.3f, -0.23f, 0.36f, -0.35f, 0.36f, -0.55f)
                curveToRelative(0f, -0.55f, -0.38f, -0.95f, -0.85f, -0.95f)
                curveToRelative(-0.5f, 0f, -0.86f, 0.37f, -0.85f, 0.95f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                curveToRelative(-0.01f, -1.13f, 0.8f, -1.95f, 1.85f, -1.95f)
                curveToRelative(1.03f, 0f, 1.85f, 0.85f, 1.85f, 1.95f)
                close()
                moveTo(9f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-5f, 9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 9f, 18f)
                curveToRelative(0.41f, 0f, 0.82f, -0.02f, 1.21f, -0.06f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, 0.05f, -6.94f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _PersonQuestionMark20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonQuestionMark20: ImageVector? = null
