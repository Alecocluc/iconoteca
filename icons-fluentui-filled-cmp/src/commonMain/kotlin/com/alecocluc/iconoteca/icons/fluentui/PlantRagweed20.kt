package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PlantRagweed20: ImageVector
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
                moveTo(7.5f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 4.94f, 0.55f)
                arcToRelative(2f, 2f, 0f, false, true, 0.88f, 3.45f)
                arcTo(2f, 2f, 0f, false, true, 12f, 12f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(4.3f)
                lineToRelative(3.15f, -3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-3.85f, 3.86f)
                verticalLineToRelative(0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.8f)
                lineToRelative(-3.85f, -3.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(3.15f, 3.14f)
                verticalLineTo(12f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -1.32f, -3.5f)
                arcToRelative(2f, 2f, 0f, false, true, 0.88f, -3.45f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.06f, -0.55f)
                close()
            }
        }.build()
        return _PlantRagweed20!!
    }

@Suppress("ObjectPropertyName")
private var _PlantRagweed20: ImageVector? = null
