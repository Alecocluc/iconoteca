package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.QuestionCircle24: ImageVector
    get() {
        if (_QuestionCircle24 != null) {
            return _QuestionCircle24!!
        }
        _QuestionCircle24 = ImageVector.Builder(
            name = "QuestionCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(0f, 1.67f)
                arcToRelative(8.34f, 8.34f, 0f, false, false, 0f, 16.66f)
                arcToRelative(8.34f, 8.34f, 0f, false, false, 0f, -16.66f)
                close()
                moveToRelative(0f, 11.83f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(0f, -8.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, 2.75f)
                curveToRelative(0f, 1.01f, -0.3f, 1.57f, -1.05f, 2.36f)
                lineToRelative(-0.17f, 0.17f)
                curveToRelative(-0.62f, 0.62f, -0.78f, 0.89f, -0.78f, 1.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                curveToRelative(0f, -1.01f, 0.3f, -1.57f, 1.05f, -2.36f)
                lineToRelative(0.17f, -0.17f)
                curveToRelative(0.62f, -0.62f, 0.78f, -0.89f, 0.78f, -1.47f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, -0.13f)
                verticalLineToRelative(0.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                arcTo(2.75f, 2.75f, 0f, false, true, 12f, 6.75f)
                close()
            }
        }.build()
        return _QuestionCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _QuestionCircle24: ImageVector? = null
