package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Diversity28: ImageVector
    get() {
        if (_Diversity28 != null) {
            return _Diversity28!!
        }
        _Diversity28 = ImageVector.Builder(
            name = "Diversity28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.19f, 4.12f)
                arcToRelative(2.02f, 2.02f, 0f, false, true, 3.62f, 0f)
                lineToRelative(2.97f, 5.9f)
                arcTo(2.05f, 2.05f, 0f, false, true, 10.96f, 13f)
                horizontalLineTo(5.04f)
                arcToRelative(2.05f, 2.05f, 0f, false, true, -1.82f, -2.98f)
                lineToRelative(2.97f, -5.9f)
                close()
                moveTo(15f, 5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 17.75f, 3f)
                horizontalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 25f, 5.75f)
                verticalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22.25f, 13f)
                horizontalLineToRelative(-4.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 15f, 10.25f)
                verticalLineToRelative(-4.5f)
                close()
                moveTo(8f, 15f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                close()
                moveToRelative(11.38f, -0.4f)
                curveToRelative(0.38f, -0.23f, 0.86f, -0.23f, 1.25f, 0f)
                lineToRelative(3.74f, 2.16f)
                curveToRelative(0.39f, 0.22f, 0.62f, 0.63f, 0.62f, 1.08f)
                verticalLineToRelative(4.32f)
                curveToRelative(0f, 0.45f, -0.23f, 0.86f, -0.62f, 1.08f)
                lineToRelative(-3.75f, 2.17f)
                curveToRelative(-0.38f, 0.22f, -0.86f, 0.22f, -1.25f, 0f)
                lineToRelative(-3.74f, -2.17f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.62f, -1.08f)
                verticalLineToRelative(-4.32f)
                curveToRelative(0f, -0.45f, 0.23f, -0.86f, 0.62f, -1.08f)
                lineToRelative(3.74f, -2.17f)
                close()
            }
        }.build()
        return _Diversity28!!
    }

@Suppress("ObjectPropertyName")
private var _Diversity28: ImageVector? = null
