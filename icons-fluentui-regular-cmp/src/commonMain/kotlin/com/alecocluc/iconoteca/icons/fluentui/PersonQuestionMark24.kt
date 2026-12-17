package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonQuestionMark24: ImageVector
    get() {
        if (_PersonQuestionMark24 != null) {
            return _PersonQuestionMark24!!
        }
        _PersonQuestionMark24 = ImageVector.Builder(
            name = "PersonQuestionMark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(0f, 7.75f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, 1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, -1.25f)
                close()
                moveToRelative(0f, -5.88f)
                curveToRelative(-1.05f, 0f, -1.86f, 0.82f, -1.85f, 1.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, -0.01f)
                curveToRelative(0f, -0.58f, 0.36f, -0.95f, 0.85f, -0.95f)
                curveToRelative(0.47f, 0f, 0.85f, 0.4f, 0.85f, 0.95f)
                curveToRelative(0f, 0.2f, -0.05f, 0.35f, -0.22f, 0.57f)
                lineToRelative(-0.1f, 0.11f)
                lineToRelative(-0.1f, 0.11f)
                lineToRelative(-0.26f, 0.3f)
                lineToRelative(-0.14f, 0.15f)
                curveToRelative(-0.38f, 0.46f, -0.53f, 0.8f, -0.53f, 1.31f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                curveToRelative(0f, -0.2f, 0.06f, -0.36f, 0.24f, -0.59f)
                lineToRelative(0.08f, -0.1f)
                lineToRelative(0.1f, -0.12f)
                lineToRelative(0.27f, -0.29f)
                lineToRelative(0.14f, -0.15f)
                curveToRelative(0.37f, -0.45f, 0.52f, -0.79f, 0.52f, -1.3f)
                curveToRelative(0f, -1.1f, -0.82f, -1.95f, -1.85f, -1.95f)
                close()
                moveToRelative(-5.48f, 0.13f)
                curveToRelative(-0.3f, 0.46f, -0.53f, 0.97f, -0.7f, 1.5f)
                horizontalLineTo(4.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.53f, 0.2f, 1.05f, 0.54f, 1.46f)
                curveTo(5.3f, 19.76f, 7.26f, 20.5f, 10f, 20.5f)
                curveToRelative(0.6f, 0f, 1.16f, -0.03f, 1.68f, -0.1f)
                curveToRelative(0.25f, 0.49f, 0.55f, 0.95f, 0.91f, 1.36f)
                curveToRelative(-0.8f, 0.16f, -1.66f, 0.24f, -2.59f, 0.24f)
                curveToRelative(-3.15f, 0f, -5.53f, -0.9f, -7.1f, -2.74f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -0.9f, -2.43f)
                verticalLineToRelative(-0.58f)
                curveTo(2f, 15f, 3.01f, 14f, 4.25f, 14f)
                horizontalLineToRelative(7.77f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
        }.build()
        return _PersonQuestionMark24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonQuestionMark24: ImageVector? = null
