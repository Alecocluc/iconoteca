package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PlantRagweed20: ImageVector
    get() {
        if (_PlantRagweed20 != null) {
            return _PlantRagweed20!!
        }
        _PlantRagweed20 = ImageVector.Builder(
            name = "PlantRagweed20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.44f, 3.05f)
                arcToRelative(2f, 2f, 0f, false, false, -0.88f, 3.45f)
                arcTo(2f, 2f, 0f, false, false, 8f, 12f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(4.3f)
                lineToRelative(-3.15f, -3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(3.85f, 3.86f)
                verticalLineToRelative(0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-0.8f)
                lineToRelative(3.85f, -3.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-3.15f, 3.14f)
                verticalLineTo(12f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, false, 1.32f, -3.5f)
                arcToRelative(2f, 2f, 0f, false, false, -0.88f, -3.45f)
                arcTo(2.5f, 2.5f, 0f, false, false, 10f, 2f)
                close()
                moveToRelative(2f, 9f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(0.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.43f, -0.75f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.6f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.43f, 0.75f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                close()
            }
        }.build()
        return _PlantRagweed20!!
    }

@Suppress("ObjectPropertyName")
private var _PlantRagweed20: ImageVector? = null
