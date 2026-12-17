package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CollectionsEmpty24: ImageVector
    get() {
        if (_CollectionsEmpty24 != null) {
            return _CollectionsEmpty24!!
        }
        _CollectionsEmpty24 = ImageVector.Builder(
            name = "CollectionsEmpty24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.11f, 8.8f)
                curveToRelative(0.34f, -0.3f, 0.75f, -0.53f, 1.2f, -0.66f)
                lineToRelative(0.24f, -0.07f)
                lineToRelative(0.16f, -0.03f)
                lineToRelative(0.18f, -0.02f)
                lineToRelative(0.18f, -0.02f)
                horizontalLineToRelative(7.68f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.24f, 3.06f)
                lineToRelative(0.01f, 0.19f)
                verticalLineToRelative(7.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                horizontalLineToRelative(-7.68f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.06f)
                lineTo(8f, 18.75f)
                verticalLineToRelative(-7.5f)
                lineToRelative(0.02f, -0.34f)
                lineToRelative(0.06f, -0.38f)
                lineToRelative(0.06f, -0.22f)
                lineToRelative(0.08f, -0.24f)
                lineToRelative(0.08f, -0.2f)
                lineToRelative(0.09f, -0.16f)
                lineToRelative(0.1f, -0.16f)
                lineToRelative(0.14f, -0.22f)
                lineToRelative(0.1f, -0.12f)
                lineToRelative(0.13f, -0.16f)
                lineToRelative(0.1f, -0.11f)
                lineToRelative(0.15f, -0.14f)
                close()
                moveToRelative(6.47f, -4.57f)
                lineToRelative(0.05f, 0.18f)
                lineToRelative(0.7f, 2.59f)
                horizontalLineToRelative(-5.08f)
                arcTo(4.25f, 4.25f, 0f, false, false, 7f, 11.25f)
                verticalLineToRelative(6.43f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -2.9f, -2.23f)
                lineToRelative(-0.05f, -0.17f)
                lineToRelative(-1.94f, -7.25f)
                curveToRelative(-0.45f, -1.67f, 0.5f, -3.39f, 2.12f, -3.92f)
                lineToRelative(0.18f, -0.06f)
                lineToRelative(7.24f, -1.94f)
                curveToRelative(1.68f, -0.45f, 3.4f, 0.5f, 3.93f, 2.12f)
                close()
            }
        }.build()
        return _CollectionsEmpty24!!
    }

@Suppress("ObjectPropertyName")
private var _CollectionsEmpty24: ImageVector? = null
