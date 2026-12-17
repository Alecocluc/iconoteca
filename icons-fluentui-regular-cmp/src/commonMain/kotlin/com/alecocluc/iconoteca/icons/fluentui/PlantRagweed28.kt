package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PlantRagweed28: ImageVector
    get() {
        if (_PlantRagweed28 != null) {
            return _PlantRagweed28!!
        }
        _PlantRagweed28 = ImageVector.Builder(
            name = "PlantRagweed28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6f)
                arcToRelative(4f, 4f, 0f, true, true, 7.95f, 0.65f)
                arcToRelative(3f, 3f, 0f, false, true, 1.03f, 5.1f)
                arcTo(3f, 3f, 0f, false, true, 17f, 17f)
                horizontalLineToRelative(-2.25f)
                verticalLineToRelative(5.69f)
                lineToRelative(4.47f, -4.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineToRelative(-5.53f, 5.53f)
                verticalLineToRelative(1.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-1.44f)
                lineToRelative(-5.53f, -5.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(4.47f, 4.47f)
                verticalLineTo(17f)
                horizontalLineTo(11f)
                arcToRelative(3f, 3f, 0f, false, true, -1.98f, -5.25f)
                arcToRelative(3f, 3f, 0f, false, true, 1.03f, -5.1f)
                arcTo(4.01f, 4.01f, 0f, false, true, 10f, 6f)
                close()
                moveToRelative(1f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, -1.04f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -4.62f, 0f)
                arcTo(0.75f, 0.75f, 0f, false, true, 11.01f, 8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _PlantRagweed28!!
    }

@Suppress("ObjectPropertyName")
private var _PlantRagweed28: ImageVector? = null
