package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WrenchScrewdriver24: ImageVector
    get() {
        if (_WrenchScrewdriver24 != null) {
            return _WrenchScrewdriver24!!
        }
        _WrenchScrewdriver24 = ImageVector.Builder(
            name = "WrenchScrewdriver24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.08f, 2.41f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.67f, -0.41f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.28f, 0f, 0.54f, 0.16f, 0.67f, 0.41f)
                lineToRelative(1f, 2f)
                curveToRelative(0.11f, 0.23f, 0.1f, 0.5f, -0.02f, 0.71f)
                lineTo(19f, 6.7f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(1.75f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-1.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(16f)
                verticalLineTo(6.7f)
                lineToRelative(-0.9f, -1.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.02f, -0.7f)
                lineToRelative(1f, -2f)
                close()
                moveTo(14f, 16f)
                verticalLineToRelative(2.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                verticalLineTo(16f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(8.83f, 2.21f)
                curveToRelative(0.2f, -0.14f, 0.47f, -0.17f, 0.7f, -0.07f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0.5f, 10f)
                verticalLineToRelative(7.32f)
                arcToRelative(2.54f, 2.54f, 0f, false, true, -5.07f, 0f)
                verticalLineToRelative(-7.33f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0.51f, -10f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.03f, 0.7f)
                verticalLineTo(6.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(2.83f)
                curveToRelative(0f, -0.25f, 0.12f, -0.48f, 0.33f, -0.62f)
                close()
            }
        }.build()
        return _WrenchScrewdriver24!!
    }

@Suppress("ObjectPropertyName")
private var _WrenchScrewdriver24: ImageVector? = null
