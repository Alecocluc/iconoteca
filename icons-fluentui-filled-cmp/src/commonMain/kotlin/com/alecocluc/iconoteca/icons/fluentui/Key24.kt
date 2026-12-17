package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Key24: ImageVector
    get() {
        if (_Key24 != null) {
            return _Key24!!
        }
        _Key24 = ImageVector.Builder(
            name = "Key24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.95f, 8.6f)
                arcToRelative(6.55f, 6.55f, 0f, false, true, 6.55f, -6.55f)
                curveToRelative(3.6f, 0f, 6.55f, 2.82f, 6.55f, 6.45f)
                arcToRelative(6.55f, 6.55f, 0f, false, true, -8.1f, 6.35f)
                curveToRelative(-0.03f, 0.67f, -0.58f, 1.2f, -1.25f, 1.2f)
                horizontalLineToRelative(-1.75f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(7.95f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(3.7f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-2.17f)
                curveToRelative(0f, -0.73f, 0.29f, -1.43f, 0.8f, -1.95f)
                lineTo(9f, 9.95f)
                arcToRelative(0.27f, 0.27f, 0f, false, false, 0.07f, -0.25f)
                arcToRelative(6.39f, 6.39f, 0f, false, true, -0.11f, -1.1f)
                close()
                moveToRelative(9.3f, -1.6f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                close()
            }
        }.build()
        return _Key24!!
    }

@Suppress("ObjectPropertyName")
private var _Key24: ImageVector? = null
